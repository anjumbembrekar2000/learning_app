package com.example.mycakestore.activities.LearnigAPP.LearningFragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.example.mycakestore.R;
import com.example.mycakestore.activities.LearnigAPP.LearningAdapter.CourseAdapter;
import com.example.mycakestore.activities.LearnigAPP.LearningModel.Course;

import java.util.ArrayList;
import java.util.List;


    public class HomeFragment extends Fragment {

        @Override
        public View onCreateView(LayoutInflater inflater, ViewGroup container,
                                 Bundle savedInstanceState) {

            View view = inflater.inflate(R.layout.fragment_home, container, false);

            RecyclerView recyclerView = view.findViewById(R.id.recyclerViewCourses);


            // Setup RecyclerView
            recyclerView.setLayoutManager(new GridLayoutManager(getActivity(), 1));

            List<Course> courseList = new ArrayList<>();
            courseList.add(new Course(
                    "Mobile App Development",
                    R.drawable.mobiled,
                    "mobile",
                    "https://youtube.com/playlist?list=PLidEcIBOZsXlucuC3EmZ8lr_T77_FsBI9&feature=shared",
                    "Learn how to build Android and iOS apps using modern tools like Android Studio, Java, Kotlin, and Flutter."
            ));

            courseList.add(new Course(
                    "Management",
                    R.drawable.managment,
                    "mana",
                    "https://youtube.com/playlist?list=PLidEcIBOZsXlucuC3EmZ8lr_T77_FsBI9&feature=shared",
                    "Gain insights into business operations, project management, leadership, and strategic planning for effective management."
            ));

            courseList.add(new Course(
                    "NIS",
                    R.drawable.network,
                    "net",
                    "https://youtube.com/playlist?list=PLFe9iOZ1HkC5V4gwbV8H8buJZhgo4cb_z&feature=shared",
                    "Explore Network and Information Security concepts, including firewalls, encryption, ethical hacking, and cybersecurity best practices."
            ));

            courseList.add(new Course(
                    "Python",
                    R.drawable.python,
                    "python",
                    "https://youtube.com/playlist?list=PL3sp5tnO0dkOYC8nNiCY0KHFTKfssIswf&feature=shared",
                    "Master Python programming — from basics to advanced topics like OOP, data structures, web development, and automation."
            ));

            courseList.add(new Course(
                    "ETI",
                    R.drawable.network,
                    "eti",
                    "https://youtube.com/playlist?list=PLmUFXlqL3HKS-rDgKr6-ZS-lvMo8KQUdQ&feature=shared",
                    "Electronic Technology and Instrumentation covers sensors, signal processing, embedded systems, and industrial automation tools."
            ));

            //  courseList.add(new Course("ETI", R.drawable.ic_baseline_add_location_24));

            CourseAdapter adapter = new CourseAdapter(courseList);
            recyclerView.setAdapter(adapter);

            return view;
        }


}
