CREATE DATABASE IF NOT EXISTS tienda_ropa
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE tienda_ropa;

-- Damos permisos al usuario dam (si ya lo tienes creado de practicas anteriores)
GRANT ALL PRIVILEGES ON tienda_ropa.* TO 'dam'@'localhost';
FLUSH PRIVILEGES;

DROP TABLE IF EXISTS productos;
DROP TABLE IF EXISTS categorias;

CREATE TABLE categorias (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_es VARCHAR(50) NOT NULL,
    nombre_eu VARCHAR(50) NOT NULL
);

CREATE TABLE productos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(20) NOT NULL UNIQUE,
    nombre_es VARCHAR(100) NOT NULL,
    nombre_eu VARCHAR(100) NOT NULL,
    descripcion_es TEXT,
    descripcion_eu TEXT,
    precio DECIMAL(10, 2) NOT NULL,
    stock INT NOT NULL,
    img VARCHAR(100),
    categoria_id INT NOT NULL,
    CONSTRAINT fk_producto_categoria
        FOREIGN KEY (categoria_id) REFERENCES categorias(id)
);

-- Insertamos las 7 categorias del XML
INSERT INTO categorias (id, nombre_es, nombre_eu) VALUES
(1, 'Camisetas', 'Kamisetak'),
(2, 'Pantalones', 'Prakak'),
(3, 'Chaquetas', 'Jakak'),
(4, 'Sudaderas', 'Sudaderak'),
(5, 'Calzado', 'Oinetakoak'),
(6, 'Accesorios', 'Osagarriak'),
(7, 'Camisas', 'Alkandorak');

-- Insertamos los 12 productos reales del XML con su categoria correspondiente
INSERT INTO productos (id, codigo, nombre_es, nombre_eu, descripcion_es, descripcion_eu, precio, stock, img, categoria_id) VALUES
(101, 'CAM001', 'Camiseta basica', 'Oinarrizko kamiseta',
 'Camiseta de estilo clasico, con cuello redondo y manga corta. Su diseño sencillo permite combinarla facilmente con pantalones vaqueros, deportivos o bermudas. Es una prenda versatil para utilizar a diario y crear conjuntos informales.',
 'Estilo klasikoko kamiseta, lepo biribilekoa eta mahuka laburrekoa. Diseinu soilari esker, erraz konbina daiteke praka bakeroekin, kirol-prakekin edo bermudekin. Egunero erabiltzeko eta jantzi informalak osatzeko jantzi erabilgarria da.',
 14.99, 40, 'camiseta_basica', 1),

(102, 'CAM002', 'Camiseta estampada', 'Kamiseta estanpatua',
 'Camiseta de manga corta con un estampado decorativo en la parte delantera. Esta prenda aporta un toque de color y personalidad a los conjuntos informales. Puede combinarse con pantalones lisos y zapatillas para conseguir un estilo urbano y desenfadado.',
 'Aurrealdean estanpatu apaingarria duen mahuka laburreko kamiseta. Jantzi honek kolorea eta nortasuna ematen die jantzi informalei. Praka lisoekin eta zapatilekin konbina daiteke, hiriko estilo lasaia lortzeko.',
 19.99, 25, 'camiseta_estampada', 1),

(103, 'PAN001', 'Pantalon vaquero', 'Praka bakeroak',
 'Pantalon vaquero de corte recto, con cierre frontal y bolsillos para guardar pequenos objetos. Su diseño denim permite combinarlo con camisetas, camisas o sudaderas. Es una opcion adecuada para el uso diario y para crear conjuntos casuales durante todo el ano.',
 'Mozketa zuzeneko praka bakeroak, aurrealdeko itxiturarekin eta objektu txikiak gordetzeko poltsikoekin. Denim diseinuari esker, kamisetekin, alkandorekin edo sudaderekin konbina daitezke. Egunerokoan erabiltzeko eta urte osoan jantzi arruntak osatzeko aukera egokia da.',
 39.99, 30, 'pantalon_vaquero', 2),

(104, 'PAN002', 'Pantalon deportivo', 'Kirol-prakak',
 'Pantalon deportivo pensado para ofrecer comodidad durante el movimiento y las actividades cotidianas. Su estilo informal permite utilizarlo para entrenar, caminar o descansar. Combina especialmente bien con camisetas, sudaderas y zapatillas deportivas.',
 'Mugimenduan eta eguneroko jardueretan erosotasuna emateko pentsatutako kirol-prakak. Estilo informalari esker, entrenatzeko, ibiltzeko edo atseden hartzeko erabil daitezke. Bereziki ondo konbinatzen dira kamisetekin, sudaderekin eta kirol-zapatilekin.',
 24.99, 22, 'pantalon_deportivo', 2),

(105, 'ABR001', 'Chaqueta vaquera', 'Jaka bakeroa',
 'Chaqueta vaquera de estilo clasico, con cierre delantero y bolsillos exteriores. Es una prenda versatil que puede llevarse sobre una camiseta o una sudadera fina cuando refresca. Su acabado denim combina facilmente con pantalones vaqueros, chinos y prendas de estilo casual.',
 'Estilo klasikoko jaka bakeroa, aurrealdeko itxiturarekin eta kanpoko poltsikoekin. Jantzi erabilgarria da, freskoa egiten duenean kamiseta baten edo sudadera mehe baten gainean eramateko. Denim akaberak erraz konbinatzen du praka bakeroekin, chinoekin eta estilo arrunteko jantziekin.',
 49.99, 10, 'chaqueta_vaquera', 3),

(106, 'ABR002', 'Sudadera', 'Sudadera',
 'Sudadera de manga larga con capucha, diseñada para aportar comodidad y una capa adicional de abrigo. Su estilo deportivo e informal resulta adecuado para el dia a dia, los paseos o los momentos de descanso. Puede combinarse con pantalones deportivos o vaqueros.',
 'Mahuka luzeko kapuxadun sudadera, erosotasuna eta babes-geruza gehigarria emateko diseinatua. Kirol-estilo informalekoa da, egunerokorako, paseoetarako edo atsedenaldietarako egokia. Kirol-prakekin edo praka bakeroekin konbina daiteke.',
 29.99, 18, 'sudadera', 4),

(107, 'CAL001', 'Zapatillas deportivas', 'Kirol-zapatilak',
 'Zapatillas deportivas con una parte superior ligera y una suela diseñada para proporcionar comodidad al caminar. Su estilo versatil permite utilizarlas tanto para actividades cotidianas como para conjuntos informales. Para entrenamientos especificos, conviene elegir un modelo adaptado al deporte que se vaya a practicar.',
 'Goiko zati arina eta ibiltzean erosotasuna emateko diseinatutako zoladun kirol-zapatilak. Estilo erabilgarriari esker, eguneroko jardueretarako zein jantzi informaletarako erabil daitezke. Entrenamendu espezifikoetarako, praktikatuko den kirolera egokitutako eredua aukeratzea komeni da.',
 59.99, 20, 'zapatillas_deportivas', 5),

(108, 'CAL002', 'Botas', 'Botak',
 'Botas de estilo casual que ofrecen una mayor cobertura del pie y del tobillo que un zapato convencional. Su diseño permite combinarlas con pantalones vaqueros, chinos y prendas de abrigo. Son una alternativa para completar conjuntos urbanos durante los meses mas frios.',
 'Estilo arrunteko botak, ohiko zapata batek baino oin eta orkatilaren estaldura handiagoa ematen dutenak. Diseinuari esker, praka bakeroekin, chinoekin eta abrigu-jantziekin konbina daitezke. Hilabete hotzenetan hiriko jantziak osatzeko alternatiba dira.',
 69.99, 12, 'botas', 5),

(109, 'ACC001', 'Gorra', 'Txanoa',
 'Gorra de estilo deportivo con visera curvada, pensada para complementar conjuntos informales y ayudar a proteger el rostro de la luz solar. Puede combinarse con camisetas, sudaderas y ropa deportiva. El ajuste dependera del sistema de cierre del modelo elegido.',
 'Kirol-estiloko txanoa, bisera kurbatuduna, jantzi informalak osatzeko eta aurpegia eguzki-argitik babesten laguntzeko pentsatua. Kamisetekin, sudaderekin eta kirol-arroparekin konbina daiteke. Doikuntza aukeratutako ereduaren itxiera-sistemaren araberakoa izango da.',
 12.99, 50, 'gorra', 6),

(110, 'CAM003', 'Camisa casual', 'Alkandora arrunta',
 'Camisa casual de manga larga con cuello clasico y cierre frontal de botones. Su diseño permite llevarla abrochada para conseguir un aspecto mas cuidado o abierta sobre una camiseta para un estilo relajado. Puede combinarse con pantalones vaqueros o chinos para distintas ocasiones.',
 'Mahuka luzeko alkandora arrunta, lepo klasikoarekin eta aurrealdean botoizko itxiturarekin. Diseinuari esker, botoiak itxita eraman daiteke itxura zainduagoa lortzeko, edo irekita kamiseta baten gainean estilo lasaia lortzeko. Praka bakeroekin edo chinoekin konbina daiteke aukera desberdinetarako.',
 34.99, 14, 'camisa_casual', 7),

(111, 'ACC002', 'Bufanda', 'Bufanda',
 'Bufanda de tejido suave y calido, pensada para proteger el cuello del frio durante los meses de invierno. Su diseno sencillo permite combinarla con chaquetas, sudaderas y prendas de abrigo.',
 'Ehun leun eta beroko bufanda, neguko hilabeteetan lepoa hotzetik babesteko pentsatua. Diseinu soilari esker, jakekin, sudaderekin eta abrigu-jantziekin konbina daiteke.',
 15.99, 35, 'bufanda', 6),

(112, 'ACC003', 'Calcetines', 'Galtzerdiak',
 'Pack de calcetines de algodon con tejido transpirable, adecuados para el uso diario. Se pueden combinar con zapatillas, botas y calzado casual.',
 'Kotoizko galtzerdi-multzoa, ehun arnasgarriarekin, egunerokoan erabiltzeko egokia. Zapatilekin, botekin eta oinetako arruntekin konbina daitezke.',
 8.99, 60, 'calcetines', 6);