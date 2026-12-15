

CREATE SCHEMA IF NOT EXISTS `Clubes` DEFAULT CHARACTER SET utf8;
USE `Clubes`;

-- Club

CREATE TABLE IF NOT EXISTS `Club` (
  `idClub` INT NOT NULL AUTO_INCREMENT,
  `nombre` VARCHAR(45) NOT NULL,
  `socios` INT NOT NULL,
  `activo` TINYINT NOT NULL,
  `fechaFundacion` DATE NOT NULL,
  PRIMARY KEY (`idClub`),
  UNIQUE INDEX `nombre_UNIQUE` (`nombre`)
) ENGINE = InnoDB;


-- Actividad

CREATE TABLE IF NOT EXISTS `Actividad` (
  `idActividad` INT NOT NULL AUTO_INCREMENT,
  `nombre` VARCHAR(45) NOT NULL,
  `cupo` INT NOT NULL,
  `disponible` TINYINT NOT NULL,
  `fechaInicio` DATE NOT NULL,
  PRIMARY KEY (`idActividad`)
) ENGINE = InnoDB;


-- Usuario 

CREATE TABLE IF NOT EXISTS `Usuario` (
  `idUsuario` INT NOT NULL AUTO_INCREMENT,
  `nombre` VARCHAR(45) NOT NULL,
  `contraseña` VARCHAR(45) NOT NULL,
  PRIMARY KEY (`idUsuario`),
  UNIQUE INDEX `nombre_UNIQUE` (`nombre`)
) ENGINE = InnoDB;


-- Inscripcion (tabla intermedia Club - Actividad)

CREATE TABLE IF NOT EXISTS `Inscripcion` (
  `idInscripcion` INT NOT NULL AUTO_INCREMENT,
  `Club_idClub` INT NOT NULL,
  `Actividad_idActividad` INT NOT NULL,
  `precios` INT NOT NULL,
  PRIMARY KEY (`idInscripcion`),
  UNIQUE INDEX `uq_club_actividad` (`Club_idClub`, `Actividad_idActividad`),
  INDEX `fk_Inscripcion_Actividad_idx` (`Actividad_idActividad`),
  CONSTRAINT `fk_Inscripcion_Club`
    FOREIGN KEY (`Club_idClub`)
    REFERENCES `Club` (`idClub`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_Inscripcion_Actividad`
    FOREIGN KEY (`Actividad_idActividad`)
    REFERENCES `Actividad` (`idActividad`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION
) ENGINE = InnoDB;








