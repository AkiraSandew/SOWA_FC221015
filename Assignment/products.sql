-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Mar 09, 2026 at 03:56 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `efurni`
--

-- --------------------------------------------------------

--
-- Table structure for table `products`
--

CREATE TABLE `products` (
  `id` bigint(20) NOT NULL,
  `name` varchar(255) NOT NULL,
  `category` varchar(255) NOT NULL,
  `price` double NOT NULL,
  `image_url` varchar(255) DEFAULT NULL,
  `in_stock` tinyint(1) DEFAULT 1,
  `stock_quantity` int(11) DEFAULT NULL,
  `brand` varchar(255) NOT NULL,
  `description` varchar(1000) DEFAULT NULL,
  `specifications` varchar(1000) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `products`
--

INSERT INTO `products` (`id`, `name`, `category`, `price`, `image_url`, `in_stock`, `stock_quantity`, `brand`, `description`, `specifications`) VALUES
(17, 'Computer Chair', 'chairs', 20000, 'images/cchair.jpg', 1, 2, '', NULL, NULL),
(18, 'Visitor Chair', 'chairs', 15000, 'images/vchair.jpg', 1, 3, '', NULL, NULL),
(19, 'Dining Table', 'tables', 30000, 'images/dtable.jpg', 1, 4, '', NULL, NULL),
(20, 'Computer Table', 'tables', 35000, 'images/ctable.jpg', 1, 1, '', NULL, NULL),
(21, 'Single Bed', 'beds', 40000, 'images/sbed.jpg', 1, 2, '', NULL, NULL),
(22, 'Double Bed', 'beds', 60000, 'images/dbed.webp', 1, 3, '', NULL, NULL),
(23, 'Double Door Cupboard', 'cupboards', 40000, 'images/scupboard.webp', 1, 2, '', NULL, NULL),
(24, 'Teak Cupboard', 'cupboards', 70000, 'images/tcupboard.webp', 1, 3, '', NULL, NULL);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `products`
--
ALTER TABLE `products`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `products`
--
ALTER TABLE `products`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=25;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
