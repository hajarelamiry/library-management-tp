package com.tp.realisation.repository;
import com.tp.realisation.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;


@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    List<Member> findByNameContainingIgnoreCase(String name);
    Optional<Member> findByPhoneNumber(String phoneNumber);
    boolean existsByPhoneNumber(String phoneNumber);
    List<Member> findByAddressContainingIgnoreCase(String address);
    Optional<Member> findByName(String name);
    @Query("SELECT m FROM Member m WHERE LOWER(m.name) LIKE LOWER(CONCAT(:prefix, '%'))")
    List<Member> findByNameStartingWith(@Param("prefix") String prefix);
    @Query("SELECT COUNT(m) FROM Member m WHERE LOWER(m.address) LIKE LOWER(CONCAT('%', :city, '%'))")
    long countByCity(@Param("city") String city);
    @Query("SELECT m FROM Member m ORDER BY m.name ASC")
    List<Member> findAllOrderByName();
    @Query("SELECT m FROM Member m WHERE LOWER(m.name) LIKE LOWER(CONCAT('%', :name, '%')) AND LOWER(m.address) LIKE LOWER(CONCAT('%', :address, '%'))")
    List<Member> searchByNameAndAddress(@Param("name") String name, @Param("address") String address);
}

