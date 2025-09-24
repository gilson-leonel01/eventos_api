package com.unoplus.www.eventos_api.service;

import com.unoplus.www.eventos_api.domain.address.Address;
import com.unoplus.www.eventos_api.domain.event.Event;
import com.unoplus.www.eventos_api.domain.event.EventRequestDTO;
import com.unoplus.www.eventos_api.repositories.AddressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;

    public void createAddress(EventRequestDTO data, Event event) {
        Address address = new Address();
        address.setCity(data.city());
        address.setUf(data.state());
        address.setEvent(event);
        addressRepository.save(address);
    }

    public Optional<Address> findByEventId(UUID eventId) {
        return addressRepository.findByEventId(eventId);
    }
}

