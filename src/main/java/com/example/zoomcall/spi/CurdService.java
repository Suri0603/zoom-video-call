package com.example.zoomcall.spi;

import com.example.zoomcall.entities.Call;
import com.example.zoomcall.entities.User;

import java.util.Optional;

public interface CurdService {
    public Call createCall(User hostUser);
    public void save(Call call);
    public Optional<Call> findById(String callId);
    public void delete(String callId);
}
