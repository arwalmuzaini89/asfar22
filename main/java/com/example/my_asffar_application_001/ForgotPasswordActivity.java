package com.example.my_asffar_application_001;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;

public class ForgotPasswordActivity extends AppCompatActivity {

    // 1. تعريف المتغيرات
    private FirebaseAuth mAuth;
    private EditText etEmailReset, etNewPassword, etConfirmNewPassword;
    private Button btnUpdatePassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgotpassword);

        // 2. تهيئة Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // 3. ربط العناصر بالـ XML
        etEmailReset = findViewById(R.id.etEmailReset);
        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmNewPassword = findViewById(R.id.etConfirmNewPassword);
        btnUpdatePassword = findViewById(R.id.btnUpdatePassword);

        // 4. برمجة زر التحديث
        btnUpdatePassword.setOnClickListener(v -> {
            String email = etEmailReset.getText().toString().trim();
            String newPassword = etNewPassword.getText().toString().trim();
            String confirmPassword = etConfirmNewPassword.getText().toString().trim();

            // التأكد من تعبئة جميع الحقول
            if (email.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // التأكد من تطابق الرمز الجديد مع التأكيد
            if (!newPassword.equals(confirmPassword)) {
                Toast.makeText(this, "Passwords do not match!", Toast.LENGTH_SHORT).show();
                return;
            }

            // إجراء إعادة تعيين كلمة المرور عبر Firebase
            mAuth.sendPasswordResetEmail(email)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            Toast.makeText(this, "Reset link sent to your email!", Toast.LENGTH_LONG).show();
                            finish(); // العودة لصفحة تسجيل الدخول
                        } else {
                            Toast.makeText(this, "Error: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                        }
                    });
        });
    }
}
