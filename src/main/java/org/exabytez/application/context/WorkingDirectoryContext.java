package org.exabytez.application.context;

import java.nio.file.Path;

public interface WorkingDirectoryContext {

    Path setWorkingDirectory(Path workingDirectory);
    Path getWorkingDirectory();
}
