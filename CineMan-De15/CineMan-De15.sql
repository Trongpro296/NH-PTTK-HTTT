-- CineMan-De15 | MySQL 8.0.16+ | Chạy trong một schema trống.
CREATE TABLE tblPhim (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    ten VARCHAR(120) NOT NULL,
    thoiLuong INT NOT NULL,
    dangChieu BOOLEAN NOT NULL,
    CHECK (thoiLuong > 0),
    CHECK (dangChieu IN (0,1))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblPhongChieu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    ten VARCHAR(120) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblSuatChieu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    phimId BIGINT NOT NULL,
    gioChieu DATETIME NOT NULL,
    ketThuc DATETIME NOT NULL,
    phongId BIGINT NOT NULL,
    UNIQUE (phongId, gioChieu),
    CHECK (ketThuc > gioChieu)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

ALTER TABLE tblSuatChieu ADD FOREIGN KEY (phimId) REFERENCES tblPhim(id);
ALTER TABLE tblSuatChieu ADD FOREIGN KEY (phongId) REFERENCES tblPhongChieu(id);
