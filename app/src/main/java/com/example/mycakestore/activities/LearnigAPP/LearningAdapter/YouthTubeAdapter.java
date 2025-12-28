package com.example.mycakestore.activities.LearnigAPP.LearningAdapter;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.example.mycakestore.R;
import com.example.mycakestore.activities.LearnigAPP.LearningModel.Course;
import com.example.mycakestore.activities.LearnigAPP.PdfListActivity;

import java.util.List;





public class YouthTubeAdapter extends RecyclerView.Adapter<YouthTubeAdapter.CourseViewHolder> {

    private List<Course> courseList;

    public YouthTubeAdapter(List<Course> courseList) {
        this.courseList = courseList;
    }

    @Override
    public CourseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_course, parent, false);
        return new CourseViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(CourseViewHolder holder, int position) {
        Course course = courseList.get(position);
        holder.courseName.setText(course.getCourseName());
        holder.courseDescription.setText(course.getDescription());
        holder.courseImage.setImageResource(course.getCourseImage());
        holder.itemView.setOnClickListener(v -> {
            String link = course.getLink();
            if (link != null && !link.isEmpty()) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(link));
                v.getContext().startActivity(intent);
            } else {
                Toast.makeText(v.getContext(), "No link available", Toast.LENGTH_SHORT).show();
            }
        });

    }

    @Override
    public int getItemCount() {
        return courseList.size();
    }

    public class CourseViewHolder extends RecyclerView.ViewHolder {
        public TextView courseName;
        public ImageView courseImage;

        TextView  courseDescription;
        public CourseViewHolder(View view) {
            super(view);
            courseName = view.findViewById(R.id.tvCourseName);
            courseImage = view.findViewById(R.id.ivCourseImage);
            courseDescription = itemView.findViewById(R.id.tvCourseDescription);
        }
    }
}

