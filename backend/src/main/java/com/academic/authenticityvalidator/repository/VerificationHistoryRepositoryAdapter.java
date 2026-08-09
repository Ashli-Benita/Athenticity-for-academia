package com.academic.authenticityvalidator.repository;

import com.academic.authenticityvalidator.entity.VerificationHistory;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public abstract class VerificationHistoryRepositoryAdapter implements VerificationHistoryRepository {

    @Override public List<VerificationHistory> findAllByOrderByVerifiedAtDesc() { return Collections.emptyList(); }
    @Override public List<VerificationHistory> findByCertificateId(Long certificateId) { return Collections.emptyList(); }

    @Override public void flush() {}
    @Override public <S extends VerificationHistory> S saveAndFlush(S entity) { return entity; }
    @Override public <S extends VerificationHistory> List<S> saveAllAndFlush(Iterable<S> entities) { return Collections.emptyList(); }
    @Override public void deleteAllInBatch(Iterable<VerificationHistory> entities) {}
    @Override public void deleteAllByIdInBatch(Iterable<Long> longs) {}
    @Override public void deleteAllInBatch() {}
    @Override public VerificationHistory getOne(Long aLong) { return null; }
    @Override public VerificationHistory getById(Long aLong) { return null; }
    @Override public VerificationHistory getReferenceById(Long aLong) { return null; }

    @Override public <S extends VerificationHistory> Optional<S> findOne(Example<S> example) { return Optional.empty(); }
    @Override public <S extends VerificationHistory> List<S> findAll(Example<S> example) { return Collections.emptyList(); }
    @Override public <S extends VerificationHistory> List<S> findAll(Example<S> example, Sort sort) { return Collections.emptyList(); }
    @Override public <S extends VerificationHistory> Page<S> findAll(Example<S> example, Pageable pageable) { return Page.empty(); }
    @Override public <S extends VerificationHistory> long count(Example<S> example) { return 0; }
    @Override public <S extends VerificationHistory> boolean exists(Example<S> example) { return false; }
    @Override public <S extends VerificationHistory, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) { return null; }

    @Override public <S extends VerificationHistory> S save(S entity) { return entity; }
    @Override public <S extends VerificationHistory> List<S> saveAll(Iterable<S> entities) { return Collections.emptyList(); }
    @Override public Optional<VerificationHistory> findById(Long aLong) { return Optional.empty(); }
    @Override public boolean existsById(Long aLong) { return false; }
    @Override public List<VerificationHistory> findAll() { return Collections.emptyList(); }
    @Override public List<VerificationHistory> findAllById(Iterable<Long> longs) { return Collections.emptyList(); }
    @Override public long count() { return 0; }
    @Override public void deleteById(Long aLong) {}
    @Override public void delete(VerificationHistory entity) {}
    @Override public void deleteAllById(Iterable<? extends Long> longs) {}
    @Override public void deleteAll(Iterable<? extends VerificationHistory> entities) {}
    @Override public void deleteAll() {}

    @Override public List<VerificationHistory> findAll(Sort sort) { return Collections.emptyList(); }
    @Override public Page<VerificationHistory> findAll(Pageable pageable) { return Page.empty(); }
}
