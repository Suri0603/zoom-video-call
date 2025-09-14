package com.example.zoomcall.service;

import com.example.zoomcall.entities.Call;
import com.example.zoomcall.entities.User;
import com.example.zoomcall.spi.CallRepository;
import com.example.zoomcall.spi.CurdService;

import java.util.Optional;
import java.util.UUID;

public class ZoomCurdService implements CurdService {
    private final CallRepository callRepository;

    public ZoomCurdService(CallRepository callRepository) {
        this.callRepository = callRepository;
    }

    @Override
    public Call createCall(User hostUser) {
        String callId = UUID.randomUUID().toString();
        Call call = new Call(callId, hostUser);
        call.setStatus(Call.Status.ONGOING);
        callRepository.save(call);
        return call;
    }

    @Override
    public void save(Call call) {
        callRepository.save(call);
    }

    @Override
    public Optional<Call> findById(String callId) {
        return callRepository.findById(callId);
    }

    @Override
    public void delete(String callId) {
        callRepository.delete(callId);
    }
}
