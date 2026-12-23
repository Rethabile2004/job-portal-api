package com.backend.jobportal.contact.service;

import com.backend.jobportal.dto.ContactRequestDto;
import com.backend.jobportal.dto.ContactResponseDto;
import com.backend.jobportal.entity.Contact;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IContactService {
    boolean saveContact(ContactRequestDto contactRequestDto);
    List<ContactResponseDto> fetchNewContactMsgsWithSort(String sortBy, String sortDir);
    List<ContactResponseDto> fetchNewContactMessages();
    boolean closeContactMsg(Long id, String status);
    Page<ContactResponseDto> fetchNewContactMsgsWithPaginationAndSort(int pageNumber, int pageSize, String sortBy, String sortDir);
}
