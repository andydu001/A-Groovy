/*

This program execute a groovy script

 */

package org.example;

import org.apache.tools.ant.Location;

import org.apache.tools.ant.Project;

import org.apache.tools.ant.Target;

import org.codehaus.groovy.ant.Groovy;
public class Main {
    public static void main(String[] args) {

        Groovy groovy = new Groovy();

        groovy.addText("class PrintName {\n" +
                "   static void main(String[] args) {\n" +
                "      try {\n" +
                "         new File('CAD.txt').withWriter('utf-8') { \n" +
                "            writer -> { \n" +
                "               writer.writeLine 'Andy';\n" +
                "               writer.writeLine 'Duverneau';\t\t\t   \n" +
                "\t\t\t}\n" +
                "         }\n" +
                "\t\t \t\t \n" +
                "         File file = new File(\"CAD.txt\") \n" +
                "         println file.text \n" +
                "\t  \n" +
                "      } catch (IOException e) {\n" +
                "         System.out.print(\"Exception\");\n" +
                "      }\t\n" +
                "   }\n" +
                "}");

        Project project = new Project();

        groovy.setProject(project);

        Location location = new Location("C:\\Users");

        Target target = new Target();

        groovy.setOwningTarget(target);

        groovy.setLocation(location);

        groovy.execute();
    }
}