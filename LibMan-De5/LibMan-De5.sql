-- LibMan-De5 | MySQL 8.0.16+ | Chạy trong một schema trống.
CREATE TABLE tblDocGia (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    hoTen VARCHAR(120) NOT NULL,
    dienThoai VARCHAR(120) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblPhieuMuon (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    docGiaId BIGINT NOT NULL,
    ngayMuon DATETIME NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblDongMuon (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    phieuId BIGINT NOT NULL,
    banId BIGINT NOT NULL,
    UNIQUE (phieuId, banId)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblBanSao (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    maVach VARCHAR(120) NOT NULL,
    taiLieuId BIGINT NOT NULL,
    UNIQUE (maVach)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblTaiLieu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    maTaiLieu VARCHAR(120) NOT NULL,
    ten VARCHAR(120) NOT NULL,
    theLoai VARCHAR(120) NOT NULL,
    UNIQUE (maTaiLieu)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

ALTER TABLE tblPhieuMuon ADD FOREIGN KEY (docGiaId) REFERENCES tblDocGia(id);
ALTER TABLE tblDongMuon ADD FOREIGN KEY (phieuId) REFERENCES tblPhieuMuon(id) ON DELETE CASCADE;
ALTER TABLE tblDongMuon ADD FOREIGN KEY (banId) REFERENCES tblBanSao(id);
ALTER TABLE tblBanSao ADD FOREIGN KEY (taiLieuId) REFERENCES tblTaiLieu(id);

CREATE VIEW vLuotMuon AS SELECT d.id AS dongMuonId, p.id AS phieuId, p.docGiaId, b.taiLieuId, p.ngayMuon FROM tblDongMuon d JOIN tblPhieuMuon p ON p.id=d.phieuId JOIN tblBanSao b ON b.id=d.banId;
