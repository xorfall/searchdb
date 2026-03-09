package org.exabytez.presentation.command.component;

import org.exabytez.application.service.DocumentProcessor;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;

@ShellComponent
public class IndexerCommand {
    DocumentProcessor documentProcessor;

    IndexerCommand(DocumentProcessor documentProcessor){
        this.documentProcessor = documentProcessor;
    }

    @ShellMethod(key = "index", value = "Index the given document")
    public String indexCmd(
            String text
    ) {
        documentProcessor.process(text);
        return "Done";
    }
}
