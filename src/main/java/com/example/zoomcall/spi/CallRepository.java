package com.example.zoomcall.spi;

import com.example.zoomcall.entities.Call;
import java.util.Optional;

public interface CallRepository {
    void save(Call call);
    Optional<Call> findById(String callId);
    void delete(String callId);
}
