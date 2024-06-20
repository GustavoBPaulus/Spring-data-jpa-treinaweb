package br.com.treinaweb.twprojects.core.exceptions;

import org.springframework.web.servlet.ModelAndView;

public class ProjectNotFound extends ModelNotFoundException {
    public ProjectNotFound(String message) {
        super(message);
    }

    public ProjectNotFound() {
        super("Projeto não encontrado!");
    }
}
