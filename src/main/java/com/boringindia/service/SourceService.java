package com.boringindia.service;

import com.boringindia.entity.Source;
import com.boringindia.repository.SourceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SourceService {

    private final SourceRepository sourceRepository;

    public SourceService(SourceRepository sourceRepository) {
        this.sourceRepository = sourceRepository;
    }

    public List<Source> getAll() {
        return sourceRepository.findAll();
    }

    public Optional<Source> getById(Long id) {
        return sourceRepository.findById(id);
    }

    public Source save(Source source) {
        return sourceRepository.save(source);
    }

    public void delete(Long id) {
        sourceRepository.deleteById(id);
    }
}
