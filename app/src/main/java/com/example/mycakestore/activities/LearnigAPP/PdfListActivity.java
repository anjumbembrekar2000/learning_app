package com.example.mycakestore.activities.LearnigAPP;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mycakestore.R;
import com.example.mycakestore.activities.LearnigAPP.LearningAdapter.PdfAdapter;
import com.example.mycakestore.activities.LearnigAPP.LearningModel.Pdf;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PdfListActivity extends AppCompatActivity {
    private static final int PICK_PDF_CODE = 1000;
    private TextView titleTextView;
    private RecyclerView pdfRecyclerView;
//    private FirebaseStorage storage;
    private FirebaseFirestore firestore;
    private Button btnUploadPdf;
    private PdfAdapter adapter;

    FirebaseFirestore db;
    private List<Pdf> pdfList = new ArrayList<>();
    private String subjectName; // Variable to hold the subject name
    private String type; // Variable to hold the subject name

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pdf_list);

        // Get the course/subject name passed through Intent
        subjectName = getIntent().getStringExtra("course_name");
        type = getIntent().getStringExtra("type");

        System.out.println("");

        btnUploadPdf = findViewById(R.id.btnUploadPdf);
        btnUploadPdf.setVisibility(View.GONE);
        db = FirebaseFirestore.getInstance();
        firestore = FirebaseFirestore.getInstance();

        // Set title for the subject
        titleTextView = findViewById(R.id.tvPdfTitle);
        titleTextView.setText("PDFs for " + subjectName);

        // Initialize RecyclerView and Adapter
        pdfRecyclerView = findViewById(R.id.recyclerViewPdf);
        adapter = new PdfAdapter(pdfList);
        pdfRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        pdfRecyclerView.setAdapter(adapter);

        db.collection("subject_pdf")
                .whereEqualTo("subjectName", type)
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            pdfList.clear();
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                Pdf pdfModel = document.toObject(Pdf.class);
                                pdfList.add(pdfModel);
                            }
                            adapter.notifyDataSetChanged();
                        } else {
                            Toast.makeText(PdfListActivity.this,
                                    "Error " + task.getException(), Toast.LENGTH_SHORT).show();
                        }
                    }
                });

    }


}
