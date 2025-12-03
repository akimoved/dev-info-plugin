package org.akimoved.maven.plugin;

import org.apache.maven.model.Developer;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;

import java.util.List;
import java.util.Properties;

/**
 * Maven Mojo для вывода информации о разработчиках из POM файла
 */
@Mojo(name = "show-developers", defaultPhase = LifecyclePhase.VALIDATE)
public class DeveloperInfoMojo extends AbstractMojo {

    @Parameter(defaultValue = "${project}", readonly = true, required = true)
    private MavenProject project;

    @Override
    public void execute() throws MojoExecutionException {
        getLog().info("=".repeat(70));
        getLog().info("ИНФОРМАЦИЯ О РАЗРАБОТЧИКАХ");
        getLog().info("=".repeat(70));

        List<Developer> developers = project.getDevelopers();

        if (developers == null || developers.isEmpty()) {
            getLog().warn("В POM файле не найдена информация о разработчиках");
            getLog().info("=".repeat(70));
            return;
        }

        getLog().info("Всего разработчиков: " + developers.size());
        getLog().info("");

        int counter = 1;
        for (Developer developer : developers) {
            displayDeveloperInfo(developer, counter++);
        }

        getLog().info("=".repeat(70));
    }

    private void displayDeveloperInfo(Developer dev, int number) {
        getLog().info("--- Разработчик #" + number + " ---");

        if (dev.getId() != null && !dev.getId().isEmpty()) {
            getLog().info("  ID: " + dev.getId());
        }

        if (dev.getName() != null && !dev.getName().isEmpty()) {
            getLog().info("  Имя: " + dev.getName());
        }

        if (dev.getEmail() != null && !dev.getEmail().isEmpty()) {
            getLog().info("  Email: " + dev.getEmail());
        }

        if (dev.getUrl() != null && !dev.getUrl().isEmpty()) {
            getLog().info("  URL: " + dev.getUrl());
        }

        if (dev.getOrganization() != null && !dev.getOrganization().isEmpty()) {
            getLog().info("  Организация: " + dev.getOrganization());
        }

        if (dev.getOrganizationUrl() != null && !dev.getOrganizationUrl().isEmpty()) {
            getLog().info("  URL организации: " + dev.getOrganizationUrl());
        }

        if (dev.getTimezone() != null && !dev.getTimezone().isEmpty()) {
            getLog().info("  Часовой пояс: " + dev.getTimezone());
        }

        List<String> roles = dev.getRoles();
        if (roles != null && !roles.isEmpty()) {
            getLog().info("  Роли: " + String.join(", ", roles));
        }

        Properties properties = dev.getProperties();
        if (properties != null && !properties.isEmpty()) {
            getLog().info("  Дополнительные свойства:");
            properties.forEach((key, value) ->
                    getLog().info("    " + key + ": " + value)
            );
        }

        getLog().info("");
    }
}
