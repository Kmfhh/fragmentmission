package com.example.fragmentmission;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

public class DashFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dash, container, false);

        Button exitBtn = view.findViewById(R.id.btn_exit);
        Button logoutBtn = view.findViewById(R.id.btn_logout);

        exitBtn.setOnClickListener(v -> {
            // Kill the app process
            android.os.Process.killProcess(android.os.Process.myPid());
            System.exit(1);
        });


        logoutBtn.setOnClickListener(v -> {
            // Go back to Home
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new HomeFragment())
                    .commit();
        });

        return view;
    }
}
