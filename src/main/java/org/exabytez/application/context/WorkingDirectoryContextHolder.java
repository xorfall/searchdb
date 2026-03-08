package org.exabytez.application.context;

import org.springframework.stereotype.Component;

import java.nio.file.Path;

@Component
public class WorkingDirectoryContextHolder implements WorkingDirectoryContext{
    Path workingDirectory = Path.of(System.getProperty("user.dir"));

    @Override
    public Path setWorkingDirectory(Path wdir) {
        workingDirectory = workingDirectory.resolve(wdir).normalize();
        return workingDirectory;
    }

    @Override
    public Path getWorkingDirectory() {
        return workingDirectory;
    }
}
