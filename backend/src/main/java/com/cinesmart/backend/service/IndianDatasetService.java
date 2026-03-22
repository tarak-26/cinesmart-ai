package com.cinesmart.backend.service;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;

import com.cinesmart.backend.model.IndianMovieData;

import jakarta.annotation.PostConstruct;

@Service
public class IndianDatasetService {

    private List<IndianMovieData> indianMovies = new ArrayList<>();

    @PostConstruct
    public void loadDataset() {
        try {
            loadFolder("archive/1950-1989");
            loadFolder("archive/1990-2009");
            loadFolder("archive/2010-2019");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadFolder(String folderName) throws Exception {
        InputStream folderStream = getClass().getClassLoader().getResourceAsStream(folderName);

        if (folderStream == null) return;

        File folder = new File(getClass().getClassLoader().getResource(folderName).getFile());

        for (File file : Objects.requireNonNull(folder.listFiles())) {
            if (file.getName().endsWith(".csv")) {
                loadCSV(file);
            }
        }
    }

    private void loadCSV(File file) throws Exception {
        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;
        boolean first = true;

        while ((line = reader.readLine()) != null) {
            if (first) {
                first = false;
                continue;
            }

            String[] data = line.split(",", 4);

            if (data.length >= 4) {
                indianMovies.add(new IndianMovieData(
                        data[0],
                        data[1],
                        data[2],
                        data[3]
                ));
            }
        }
    }

    public List<IndianMovieData> getIndianMovies() {
        return indianMovies;
    }
}