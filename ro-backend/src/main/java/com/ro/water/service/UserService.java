package com.ro.water.service;

import com.ro.water.dto.request.RegisterRequest;
import com.ro.water.dto.response.UserResponse;
import com.ro.water.exception.BadRequestException;
import com.ro.water.exception.ResourceNotFoundException;
import com.ro.water.model.User;
import com.ro.water.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional
    public UserResponse register(RegisterRequest request) {
        if (userRepository.existsByPhone(request.getPhone())) {
            throw new BadRequestException("رقم الهاتف مسجل مسبقاً");
        }

        User user = User.builder()
                .phone(request.getPhone())
                .name(request.getName())
                .firebaseUid(request.getFirebaseUid())
                .role(request.getRole())
                .build();

        user = userRepository.save(user);
        return UserResponse.fromEntity(user);
    }

    public UserResponse getByFirebaseUid(String firebaseUid) {
        User user = userRepository.findByFirebaseUid(firebaseUid)
                .orElseThrow(() -> new ResourceNotFoundException("المستخدم غير موجود"));
        return UserResponse.fromEntity(user);
    }

    public UserResponse getById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("المستخدم غير موجود"));
        return UserResponse.fromEntity(user);
    }

    public User getUserEntityByFirebaseUid(String firebaseUid) {
        return userRepository.findByFirebaseUid(firebaseUid)
                .orElseThrow(() -> new ResourceNotFoundException("المستخدم غير موجود"));
    }

    @Transactional
    public UserResponse updateProfile(String firebaseUid, String name, String address) {
        User user = getUserEntityByFirebaseUid(firebaseUid);
        if (name != null) user.setName(name);
        if (address != null) user.setAddress(address);
        user = userRepository.save(user);
        return UserResponse.fromEntity(user);
    }

    @Transactional
    public void updateLocation(String firebaseUid, Double latitude, Double longitude) {
        User user = getUserEntityByFirebaseUid(firebaseUid);
        user.setLatitude(latitude);
        user.setLongitude(longitude);
        userRepository.save(user);
    }

    public boolean existsByPhone(String phone) {
        return userRepository.existsByPhone(phone);
    }

    @Transactional
    public void updateFcmToken(String firebaseUid, String fcmToken) {
        User user = getUserEntityByFirebaseUid(firebaseUid);
        user.setFcmToken(fcmToken);
        userRepository.save(user);
    }
}
