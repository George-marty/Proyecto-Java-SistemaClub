-- La contraseña esta en hash MD5, la clave es: 1234 , junto al usuario nombre juan

INSERT INTO `Usuario` (`nombre`, `contraseña`) VALUES
  ('juan', '81dc9bdb52d04dc20036dbd8313ed055');

-- INNER JOIN utilizado para mostrar Inscripcion, club y actividad en la tabla.
SELECT i.idInscripcion,c.nombre AS Nombre_Club, c.activo,
       a.nombre AS Nombre_Actividad, a.disponible,
       i.precios AS precios
FROM `Inscripcion` AS i
INNER JOIN `Club` AS c ON c.idClub = i.Club_idClub
INNER JOIN `Actividad` AS a ON a.idActividad = i.Actividad_idActividad;