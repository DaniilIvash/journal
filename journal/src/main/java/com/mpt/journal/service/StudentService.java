package com.mpt.journal.service;


import com.mpt.journal.entity.StudentEntity;
import com.mpt.journal.model.StudentModel;

import java.util.List;

public interface StudentService {
    // Базовые методы
    List<StudentModel> findAllStudent();
    StudentModel findStudentById(int id);
    StudentModel addStudent(StudentModel student);
    StudentModel updateStudent(StudentModel student);
    void deleteStudent(int id);

    // Поиск по параметрам
    List<StudentModel> findStudentsByName(String name);
    List<StudentModel> findStudentsByLastName(String lastName);
    List<StudentModel> findStudentsByFirstName(String firstName);
    List<StudentModel> findStudentsByMiddleName(String middleName);

    // Фильтрация
    List<StudentModel> filterStudents(String name, String lastName, String firstName);

    // Множественное удаление
    void deleteMultipleStudents(List<Integer> ids);

    // Логическое и физическое удаление
    void softDeleteStudent(int id);
    void hardDeleteStudent(int id);

    // Пагинация
    List<StudentModel> findAllStudents(int page, int size);

}
