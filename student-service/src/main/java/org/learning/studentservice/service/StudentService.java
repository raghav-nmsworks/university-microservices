package org.learning.studentservice.service;


import org.learning.studentservice.entity.Student;
import org.learning.studentservice.feignClients.AddressFeignClient;
import org.learning.studentservice.repository.StudentRepository;
import org.learning.studentservice.request.CreateStudentRequest;
import org.learning.studentservice.response.AddressResponse;
import org.learning.studentservice.response.StudentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.amqp.RabbitConnectionDetails;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class StudentService {
    @Autowired
    StudentRepository studentRepository;
    @Autowired
    WebClient webClient;

    @Autowired
    AddressFeignClient feignClient;

    public StudentResponse createStudent(CreateStudentRequest createStudentRequest) {

        Student student = new Student();
        student.setFirstName(createStudentRequest.getFirstName());
        student.setLastName(createStudentRequest.getLastName());
        student.setEmail(createStudentRequest.getEmail());

        student.setAddressId(createStudentRequest.getAddressId());
        student = studentRepository.save(student);

        StudentResponse studentResponse = new StudentResponse(student);
        studentResponse.setAddressResponse(feignClient.getById(student.getAddressId()));

        return studentResponse;
    }

    public StudentResponse getById (long id) {
        //return new StudentResponse(studentRepository.findById(id).get());
        Student student = studentRepository.findById(id).get();
        StudentResponse studentResponse = new StudentResponse(student);
//        studentResponse.setAddressResponse(getAddressById(student.getAddressId()));
        studentResponse.setAddressResponse(feignClient.getById(student.getAddressId()));
        return studentResponse;
    }

    public AddressResponse getAddressById(long id){
        Mono<AddressResponse> addressResponseMono = webClient.get().uri("/getById/" + id)
                .retrieve()
                .bodyToMono(AddressResponse.class);
        return addressResponseMono.block();
    }
}
