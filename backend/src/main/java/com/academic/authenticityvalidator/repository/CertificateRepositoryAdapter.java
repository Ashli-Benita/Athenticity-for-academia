package com.academic.authenticityvalidator.repository;

import com.academic.authenticityvalidator.entity.Certificate;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public abstract class CertificateRepositoryAdapter implements CertificateRepository {

    @Override public Optional<Certificate> findByCertificateNumber(String certificateNumber) { return Optional.empty(); }
    @Override public List<Certificate> findByStudentId(Long studentDbId) { return Collections.emptyList(); }
    @Override public Optional<Certificate> findByVerificationHash(String verificationHash) { return Optional.empty(); }
    @Override public boolean existsByCertificateNumber(String certificateNumber) { return false; }

    @Override public void flush() {}
    @Override public <S extends Certificate> S saveAndFlush(S entity) { return entity; }
    @Override public <S extends Certificate> List<S> saveAllAndFlush(Iterable<S> entities) { return Collections.emptyList(); }
    @Override public void deleteAllInBatch(Iterable<Certificate> entities) {}
    @Override public void deleteAllByIdInBatch(Iterable<Long> longs) {}
    @Override public void deleteAllInBatch() {}
    @Override public Certificate getOne(Long aLong) { return null; }
    @Override public Certificate getById(Long aLong) { return null; }
    @Override public Certificate getReferenceById(Long aLong) { return null; }

    @Override public <S extends Certificate> Optional<S> findOne(Example<S> example) { return Optional.empty(); }
    @Override public <S extends Certificate> List<S> findAll(Example<S> example) { return Collections.emptyList(); }
    @Override public <S extends Certificate> List<S> findAll(Example<S> example, Sort sort) { return Collections.emptyList(); }
    @Override public <S extends Certificate> Page<S> findAll(Example<S> example, Pageable pageable) { return Page.empty(); }
    @Override public <S extends Certificate> long count(Example<S> example) { return 0; }
    @Override public <S extends Certificate> boolean exists(Example<S> example) { return false; }
    @Override public <S extends Certificate, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) { return null; }

    @Override public <S extends Certificate> S save(S entity) { return entity; }
    @Override public <S extends Certificate> List<S> saveAll(Iterable<S> entities) { return Collections.emptyList(); }
    @Override public Optional<Certificate> findById(Long aLong) { return Optional.empty(); }
    @Override public boolean existsById(Long aLong) { return false; }
    @Override public List<Certificate> findAll() { return Collections.emptyList(); }
    @Override public List<Certificate> findAllById(Iterable<Long> longs) { return Collections.emptyList(); }
    @Override public long count() { return 0; }
    @Override public void deleteById(Long aLong) {}
    @Override public void delete(Certificate entity) {}
    @Override public void deleteAllById(Iterable<? extends Long> longs) {}
    @Override public void deleteAll(Iterable<? extends Certificate> entities) {}
    @Override public void deleteAll() {}

    @Override public List<Certificate> findAll(Sort sort) { return Collections.emptyList(); }
    @Override public Page<Certificate> findAll(Pageable pageable) { return Page.empty(); }
}
