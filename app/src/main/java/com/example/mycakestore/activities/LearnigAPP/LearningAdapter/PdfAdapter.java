package com.example.mycakestore.activities.LearnigAPP.LearningAdapter;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mycakestore.R;
import com.example.mycakestore.activities.LearnigAPP.LearningModel.Pdf;

import java.util.List;


public class PdfAdapter extends RecyclerView.Adapter<PdfAdapter.PdfViewHolder> {

    private List<Pdf> pdfList;

    public PdfAdapter(List<Pdf> pdfList) {
        this.pdfList = pdfList;
    }

    @Override
    public PdfViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_pdf, parent, false);
        return new PdfViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(PdfViewHolder holder, int position) {
        Pdf pdf = pdfList.get(position);
        holder.pdfName.setText(pdf.getName());
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setDataAndType(Uri.parse(pdf.getUrl()), "application/pdf");
            intent.setFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);

            try {
                v.getContext().startActivity(intent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(v.getContext(), "No PDF viewer found", Toast.LENGTH_SHORT).show();
            }
        });

    }

    @Override
    public int getItemCount() {
        return pdfList.size();
    }

    public class PdfViewHolder extends RecyclerView.ViewHolder {
        public TextView pdfName;

        public PdfViewHolder(View view) {
            super(view);
            pdfName = view.findViewById(R.id.tvPdfName);
        }
    }
}

