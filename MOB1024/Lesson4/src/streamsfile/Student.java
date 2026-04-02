/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package streamsfile;

import java.io.Serializable;

/**
 *
 * @author ADMIN
 */
// Muốn ghi đối tượng vào file bắt buộc phải implements Serializable
public class Student implements Serializable{
    private int id;
    private String name;
    private double GPA;

    public Student(int id, String name, double GPA) {
        this.id = id;
        this.name = name;
        this.GPA = GPA;
    }

    @Override
    public String toString() {
        return "Student{" + "id=" + id + ", name=" + name + ", GPA=" + GPA + '}';
    }
    
}
