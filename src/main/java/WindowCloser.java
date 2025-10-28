import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.fileEditor.FileEditorManager;
import com.intellij.openapi.ui.Messages;
import com.intellij.openapi.vfs.VirtualFile;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;


public class WindowCloser extends AnAction {

    @Override
    public void actionPerformed(@NotNull AnActionEvent e) {
        FileEditorManager fileEditorManager = FileEditorManager.getInstance(Objects.requireNonNull(e.getProject()));
        VirtualFile currentFile = fileEditorManager.getSelectedFiles()[0];

        if (currentFile != null) {
            fileEditorManager.closeFile(currentFile);
            Messages.showMessageDialog("File was successfully closed!", "Window Closer", Messages.getInformationIcon());
        }
    }
}