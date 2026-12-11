package tn.m104.rh.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.m104.rh.entity.Student;
import tn.m104.rh.repository.StudentRepository;

import java.util.List;

@ExtendWith(MockitoExtension.class)
class StudentServiceImplTest {

    @Mock
    StudentRepository studentRepository;

    @InjectMocks
    StudentServiceImpl studentService;

    Student student = new Student(1, "name1", "adress1", 20.00);

    List<Student> listStudents = List.of(
            new Student(2, "name2", "adress2", 30.00),
            new Student(3, "name3", "adress3", 10.00)
    );

    @Test
    void testGetStudents() {
        Mockito.when(studentRepository.findAll()).thenReturn(listStudents);

        List<Student> result = studentService.getStudents();

        Assertions.assertEquals(2, result.size());
        Mockito.verify(studentRepository, Mockito.times(1)).findAll();
    }

    @Test
    void testAddStudent() {
        Mockito.when(studentRepository.save(Mockito.any(Student.class)))
                .thenReturn(student);

        studentService.registerStudent(student);

        Mockito.verify(studentRepository, Mockito.times(1)).save(student);
    }
}