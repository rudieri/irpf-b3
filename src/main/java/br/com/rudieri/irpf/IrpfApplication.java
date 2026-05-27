package br.com.rudieri.irpf;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.shell.core.InteractiveShellRunner;
import org.springframework.shell.core.NonInteractiveShellRunner;
import org.springframework.shell.core.ShellRunner;
import org.springframework.shell.core.command.annotation.EnableCommand;

@SpringBootApplication
public class IrpfApplication {

    public static void main(String[] args) throws Exception {
        SpringApplication.run(IrpfApplication.class, args);
    }

}
