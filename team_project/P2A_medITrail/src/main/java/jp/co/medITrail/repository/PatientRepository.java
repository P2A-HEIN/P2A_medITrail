package jp.co.medITrail.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jp.co.medITrail.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Integer> {

	@Query(value = "SELECT PATIENT_SEQ.NEXTVAL FROM DUAL", nativeQuery = true)
	Integer getNextPatient();

	Patient findByPatIdAndHosIdAndDeleteFlag(Integer patId, Integer hosId, Integer deleteFlag);

	List<Patient> findByHosIdAndDeleteFlagOrderByPatIdAsc(Integer hosId, Integer deleteFlag);

	List<Patient> findByHosIdAndDeleteFlagAndPatNameContainingOrderByPatIdAsc(
			Integer hosId, Integer deleteFlag, String patName);

	@Query(value = """
			SELECT DISTINCT p.*
			FROM PATIENTS p
			JOIN MEDICAL_RECORDS m
			    ON p.PAT_ID = m.PAT_ID
			JOIN EMPLOYEES e
			    ON (m.CREATED_EMP_ID = e.EMP_ID
			        OR m.UPDATED_EMP_ID = e.EMP_ID)
			WHERE p.HOS_ID = :hosId
			    AND p.DELETE_FLAG = 0
			    AND e.HOS_ID = :hosId
			    AND e.EMP_NAME LIKE '%' || :keyword || '%'
			ORDER BY p.PAT_ID ASC
			""", nativeQuery = true)
	List<Patient> searchByEmployeeName(
			@Param("hosId") Integer hosId,
			@Param("keyword") String keyword);
}