package com.example.mycakestore.activities.LearnigAPP.LearningFragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.fragment.app.Fragment;

import com.example.mycakestore.R;
import com.example.mycakestore.activities.LoginActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import de.hdodenhof.circleimageview.CircleImageView;


public class ProfileFragment extends Fragment {

    private EditText nameField, emailField, addressField, phoneField;
    private CircleImageView profileImage;
    private Button logoutButton;

    private FirebaseAuth auth;
    private FirebaseUser currentUser;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        // Initialize Firebase Auth
        auth = FirebaseAuth.getInstance();
        currentUser = auth.getCurrentUser();

        // Bind UI elements
        nameField = view.findViewById(R.id.profile_name);
        emailField = view.findViewById(R.id.profile_email);
        addressField = view.findViewById(R.id.profile_address);
        phoneField = view.findViewById(R.id.profile_Phno);
        profileImage = view.findViewById(R.id.profile_img);
        logoutButton = view.findViewById(R.id.update);

        // Populate fields if user is logged in
        if (currentUser != null) {
            emailField.setText(currentUser.getEmail());

            // FirebaseAuth doesn't store name, phone or address by default,
            // so either set manually or fetch from Firestore/Realtime DB
            if (currentUser.getDisplayName() != null) {
                nameField.setText(currentUser.getDisplayName());
            }
            if (currentUser.getPhoneNumber() != null) {
                phoneField.setText(currentUser.getPhoneNumber());
            }
        }

        // Logout functionality
        logoutButton.setOnClickListener(v -> {
            auth.signOut();
            startActivity(new Intent(getContext(), LoginActivity.class));
            requireActivity().finish();
        });

        return view;
    }
}
