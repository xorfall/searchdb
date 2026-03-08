package org.exabytez.presentation.command.component;

import org.exabytez.application.context.WorkingDirectoryContext;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;
import org.springframework.shell.standard.ShellOption;

import java.nio.file.Path;

@ShellComponent
public class WDIRCommand {
    WorkingDirectoryContext wdirContext;

    WDIRCommand(WorkingDirectoryContext workingDirectoryContext){
        this.wdirContext = workingDirectoryContext;
    }

    @ShellMethod(key = "set wdir", value = "Set working directory")
    public String setWdir(
            @ShellOption(value = {"--path", "-p"}, defaultValue = ".")
            String path
    )
    {
        return wdirContext.setWorkingDirectory(Path.of(path)).toString();
    }

    @ShellMethod(key = "get wdir", value = "Get working directory. Same as pwd")
    public String getWdir()
    {
        return wdirContext.getWorkingDirectory().toString();
    }

    @ShellMethod(key = "pwd", value = "Get working directory. Same as pwd")
    public String getPwd()
    {
        return getWdir();
    }
}