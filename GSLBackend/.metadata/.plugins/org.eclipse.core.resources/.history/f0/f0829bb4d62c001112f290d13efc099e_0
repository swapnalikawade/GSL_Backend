package com.jwt.oauth.config.user;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.jwt.oauth.entity.UserInfoEntity;
import com.jwt.oauth.repo.UserInfoRepo;

import java.util.List;

/**
 * @author atquil
 */
@RequiredArgsConstructor
@Component
@Slf4j
public class InitialUserInfo implements CommandLineRunner {
    private final UserInfoRepo userInfoRepo;
    private final PasswordEncoder passwordEncoder;
    @Override
    
    public void run(String... args) throws Exception {

//        UserInfoEntity head = new UserInfoEntity();
//        head.setEmployeeCode("EMP001");
//        head.setUserName("Manager");
//        head.setDepartmentCode("DEP002");
//        head.setUserRole("ROLE_MANAGER");
//        head.setUserPassword(passwordEncoder.encode("password"));
//        head.setUserStatus("Active");
//
//        UserInfoEntity admin = new UserInfoEntity();
//        admin.setEmployeeCode("EMP002");
//        admin.setUserName("Admin");
//        admin.setDepartmentCode("DEP002");   // ✅ FIX
//        admin.setUserRole("ROLE_ADMIN");
//        admin.setUserPassword(passwordEncoder.encode("password"));
//        admin.setUserStatus("Active");
//
//        UserInfoEntity branch = new UserInfoEntity();
//        branch.setEmployeeCode("EMP003");
//        branch.setUserName("Branch");
//        branch.setDepartmentCode("DEP002");  // ✅ FIX
//        branch.setUserRole("ROLE_BRANCH");
//        branch.setUserPassword(passwordEncoder.encode("password"));
//        branch.setUserStatus("Active");
//
//        userInfoRepo.saveAll(List.of(head, admin, branch));

        // ❌ हे extra remove कर
        // userInfoRepo.saveAll(List.of(admin));
    }
}
