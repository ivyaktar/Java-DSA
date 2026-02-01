public class DirectoryPrinter {

    static class DirectoryNode {
        String name;
        boolean isFolder;
        DirectoryNode current;
        DirectoryNode next;

        public DirectoryNode(String name, boolean isFolder) {
            this.name = name;
            this.isFolder = isFolder;
            this.current = null;
            this.next = null;
        }

        public DirectoryNode(String name, boolean isFolder, DirectoryNode current, DirectoryNode next) {
            this.name = name;
            this.isFolder = isFolder;
            this.current = current;
            this.next = next;
        }
    }

    public static void printAllDirectories(DirectoryNode root, int level) {
        if (root == null) {
            return;
        }

        // Print indentation based on current level
        for (int i = 0; i < level; i++) {
            System.out.print("\t");
        }

        // Print current node's name and type
        System.out.print(root.name);
        System.out.println(root.isFolder ? " (Folder)" : " (File)");

        // If it's a folder, recursively print its children (current)
        if (root.isFolder) {
            printAllDirectories(root.current, level + 1);
        }

        // Print all siblings at this level (next)
        printAllDirectories(root.next, level);
    }

    public static void main(String[] args) {
        // Sample directory structure
        DirectoryNode root = new DirectoryNode("root", true);

        // Files in the root folder
        root.current = new DirectoryNode("book.txt", false);

        // Anime folder inside root
        DirectoryNode animeFolder = new DirectoryNode("Anime", true);
        animeFolder.current = new DirectoryNode("Attack On Titan", true);
        animeFolder.current.current = new DirectoryNode("AOTS1E1.mkv", false);
        animeFolder.current.current.next = new DirectoryNode("AOTS1E2.mkv", false);

        // Connect Anime folder as the sibling of book.txt
        root.current.next = animeFolder;

        // Movie folder inside root
        DirectoryNode movieFolder = new DirectoryNode("Movie", true);
        movieFolder.current = new DirectoryNode("Captain America.mkv", false);

        // Connect the Movie folder as the sibling of the Anime folder
        root.current.next.next = movieFolder;

        // Print the directory structure
        printAllDirectories(root, 0);
    }
}