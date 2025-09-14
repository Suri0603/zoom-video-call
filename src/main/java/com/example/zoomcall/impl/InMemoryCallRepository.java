package com.example.zoomcall.impl;

import com.example.zoomcall.entities.Call;
import com.example.zoomcall.spi.CallRepository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryCallRepository implements CallRepository {
    private final Map<String, Call> store = new ConcurrentHashMap<>();

    @Override
    public void save(Call call) {
        store.put(call.getCallId(), call);
    }

    @Override
    public Optional<Call> findById(String callId) {
        // can be taken from cache.
        return Optional.ofNullable(store.get(callId));
    }

    @Override
    public void delete(String callId) {
        store.remove(callId);
    }
}
