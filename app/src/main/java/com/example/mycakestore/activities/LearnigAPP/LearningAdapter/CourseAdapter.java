package com.example.mycakestore.activities.LearnigAPP.LearningAdapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mycakestore.R;
import com.example.mycakestore.activities.LearnigAPP.LearningModel.Course;
import com.example.mycakestore.activities.LearnigAPP.PdfListActivity;


import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    private List<Course> courseList;

    public CourseAdapter(List<Course> courseList) {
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
            Intent intent = new Intent(v.getContext(), PdfListActivity.class);
            intent.putExtra("course_name", course.getCourseName());
            intent.putExtra("type", course.getype());
            v.getContext().startActivity(intent);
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

