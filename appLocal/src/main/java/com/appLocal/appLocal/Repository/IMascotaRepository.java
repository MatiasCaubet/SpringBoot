package com.appLocal.appLocal.Repository;

import com.appLocal.appLocal.Model.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface IMascotaRepository extends JpaRepository<Mascota, Long> {


}
