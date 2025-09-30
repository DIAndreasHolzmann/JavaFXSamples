
package application;


import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import javafx.collections.ObservableList;
import javafx.scene.control.TreeItem;

public class PathTreeItem extends TreeItem<Path>{
	private boolean childrenLoaded = false;
	private boolean leafPropertyComputed = false;
	private boolean leafNode = false;

	public PathTreeItem(Path path) {
		super(path);	
	}

	@Override 
	public ObservableList<TreeItem<Path>> getChildren() {
		if (!childrenLoaded) {
			childrenLoaded = true;
			populateChildren(this);
		}
		return super.getChildren();
	}

	@Override 
	public boolean isLeaf() {
		if (!leafPropertyComputed) {
			leafPropertyComputed = true;
			Path path = this.getValue();
			leafNode = !Files.isDirectory(path);
		}
		return leafNode;
	}
	
	private void populateChildren(TreeItem<Path> item) {
		item.getChildren().clear();
		if (item.getParent() == null) {
			// Add root directories
			for (Path p : FileSystems.getDefault().getRootDirectories()) {
				item.getChildren().add(new PathTreeItem(p));
			}
		} else {
			Path path = item.getValue(); 
			// Populate sub-directories and files
			if (Files.isDirectory(path)) {
				try {
				Files.list(path).forEach(
					p -> item.getChildren().add(new PathTreeItem(p)));
				}
				catch(IOException e) {
					e.printStackTrace();
				}
			}
		}
	}

	
}
