/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.studentadministration.model;

public class Module {

    private String moduleCode;
    private String moduleName;

    // Empty constructor
    public Module() {
    }

    // Constructor
    public Module(String moduleCode, String moduleName) {
        this.moduleCode = moduleCode;
        this.moduleName = moduleName;
    }

    // Getter for moduleCode
    public String getModuleCode() {
        return moduleCode;
    }

    // Setter for moduleCode
    public void setModuleCode(String moduleCode) {
        this.moduleCode = moduleCode;
    }

    // Getter for moduleName
    public String getModuleName() {
        return moduleName;
    }

    // Setter for moduleName
    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }

    @Override
    public String toString() {
        return moduleName + " (" + moduleCode + ")";
    }
}