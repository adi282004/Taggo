package com.taggo.backend;


import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.UserRecord;

public class FirebaseUserService {

    public static boolean updateUserPasswordByEmail(String email, String newPassword) {
        try {
            UserRecord user = FirebaseAuth.getInstance().getUserByEmail(email);

            UserRecord.UpdateRequest request = new UserRecord.UpdateRequest(user.getUid())
                    .setPassword(newPassword);

            FirebaseAuth.getInstance().updateUser(request);
            System.out.println("Password updated for user: " + email);
            return true;

        } catch (Exception e) {
            System.err.println("Failed to update password: " + e.getMessage());
            return false;
        }
    }
}



