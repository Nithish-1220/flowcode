package org.example.flowcode;//import com.github.javaparser.*;
//import com.github.javaparser.ast.*;
//import com.github.javaparser.ast.body.*;
//
//import java.io.File;
//
//public class JavaCodeParser {
//
// public static void main(String[] args) throws Exception {
// File javaFile = new File("src/main/java/Sample.java");
// CompilationUnit cu = StaticJavaParser.parse(javaFile);
// for (ClassOrInterfaceDeclaration clazz : cu.findAll(ClassOrInterfaceDeclaration.class)) {
// printClass(clazz);
// }
// }
//
// private static void printClass(ClassOrInterfaceDeclaration clazz) {
// System.out.println("Class: " + clazz.getName());
//
// for (MethodDeclaration method : clazz.getMethods()) {
// printMethod(method);
// }
// }
//
// private static void printMethod(MethodDeclaration method) {
// System.out.println(" Method: " + method.getName());
// System.out.println(" Return Type: " + method.getType());
//
// for (Parameter param : method.getParameters()) {
// System.out.println(" Param: " + param.getName() + " : " + param.getType());
// }
//
// System.out.println();
// }
//}


import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.body.Parameter;
import com.github.javaparser.ast.expr.MethodCallExpr;

import java.io.File;

public class JavaCodeParser {

    public static void main(String[] args) throws Exception {
        File javaFile = new File("src/main/java/Sample.java");

        CompilationUnit cu = StaticJavaParser.parse(javaFile);

        for (ClassOrInterfaceDeclaration clazz :
                cu.findAll(ClassOrInterfaceDeclaration.class)) {
            printClass(clazz);
        }
    }

    private static void printClass(ClassOrInterfaceDeclaration clazz) {
        System.out.println("Class: " + clazz.getName());

        for (MethodDeclaration method : clazz.getMethods()) {
            printMethod(method);
        }
    }

    private static void printMethod(MethodDeclaration method) {
        System.out.println(" Method: " + method.getName());
        System.out.println(" Return Type: " + method.getType());

        for (Parameter param : method.getParameters()) {
            System.out.println(
                    " Param: " + param.getName() + " : " + param.getType()
            );
        }

        for (MethodCallExpr call : method.findAll(MethodCallExpr.class)) {
            printMethodCall(call);
        }

        System.out.println();
    }

    private static void printMethodCall(MethodCallExpr call) {
        System.out.println(" Method Call: " + call.getName());

        call.getScope().ifPresent(scope ->
                System.out.println(" Called on: " + scope)
        );

        call.getArguments().forEach(arg ->
                System.out.println(" Arg: " + arg)
        );
    }
}