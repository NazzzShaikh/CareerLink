-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Aug 31, 2024 at 07:57 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `careerlink`
--

DELIMITER $$
--
-- Procedures
--
CREATE DEFINER=`root`@`localhost` PROCEDURE `viewApplication` (IN `in_companyId` INT(10), OUT `out_applicationId` INT, OUT `out_userId` INT(10), OUT `out_userName` VARCHAR(50), OUT `out_companyName` VARCHAR(50))   Select application_id,user_id,user_username,company_name INTO out_applicationId,out_userId,out_userName ,out_companyName from job_applied_to WHERE company_id=in_companyId$$

DELIMITER ;

-- --------------------------------------------------------

--
-- Table structure for table `accepted_user`
--

CREATE TABLE `accepted_user` (
  `accepted_id` int(10) NOT NULL,
  `user_id` int(10) DEFAULT NULL,
  `user_username` varchar(50) DEFAULT NULL,
  `company_id` int(10) DEFAULT NULL,
  `company_name` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `accepted_user`
--

INSERT INTO `accepted_user` (`accepted_id`, `user_id`, `user_username`, `company_id`, `company_name`) VALUES
(1, 1, 'john_doe', 101, 'TechCorp'),
(2, 1, 'john_doe', 101, 'TechCorp'),
(3, 1, 'john_doe', 101, 'TechCorp'),
(4, 1, 'john_doe', 101, 'TechCorp');

-- --------------------------------------------------------

--
-- Table structure for table `admin`
--

CREATE TABLE `admin` (
  `admin_id` int(11) NOT NULL,
  `admin_username` varchar(50) NOT NULL,
  `admin_fullname` varchar(50) DEFAULT NULL,
  `email` varchar(100) NOT NULL,
  `admin_password` varchar(50) NOT NULL,
  `admin_created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `admin`
--

INSERT INTO `admin` (`admin_id`, `admin_username`, `admin_fullname`, `email`, `admin_password`, `admin_created_at`) VALUES
(1, 'admin123', 'John Doe', 'johndoe@example.com', 'pass', '2024-08-21 03:32:42');

-- --------------------------------------------------------

--
-- Table structure for table `bio`
--

CREATE TABLE `bio` (
  `user_id` int(15) NOT NULL,
  `user_fullname` varchar(50) NOT NULL,
  `user_skills` varchar(50) NOT NULL,
  `user_experience` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `bio`
--

INSERT INTO `bio` (`user_id`, `user_fullname`, `user_skills`, `user_experience`) VALUES
(3, 'naznin', 'coding', 'abcd'),
(4, 'aaaa', 'SQL', '2yr'),
(5, 'bbbb', 'DS', '3yr');

-- --------------------------------------------------------

--
-- Table structure for table `company`
--

CREATE TABLE `company` (
  `company_id` int(11) NOT NULL,
  `company_name` varchar(50) NOT NULL,
  `company_field` varchar(50) NOT NULL,
  `company_email` varchar(50) NOT NULL,
  `company_password` varchar(50) NOT NULL,
  `company_phone_number` varchar(50) DEFAULT NULL,
  `number_of_vacancies` int(10) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `company`
--

INSERT INTO `company` (`company_id`, `company_name`, `company_field`, `company_email`, `company_password`, `company_phone_number`, `number_of_vacancies`) VALUES
(1, 'TCS1', 'tech', 'TCS@gmail.com', '1234', '798978461', 3),
(2, 'Google', 'Technology', 'contact@google.com', 'hashedPassword1', '650-253-0000', 20),
(3, 'Apple', 'Technology', 'info@apple.com', 'hashedPassword2', '408-996-1010', 15),
(4, 'Microsoft', 'Technology', 'support@microsoft.com', 'hashedPassword3', '425-882-8080', 10),
(5, 'Amazon', 'E-commerce', 'hello@amazon.com', 'hashedPassword4', '888-280-4331', 25),
(6, 'Tesla', 'Automotive', 'contact@tesla.com', 'hashedPassword5', '650-681-5000', 12),
(7, 'ij', 'edu', 'lj@lj.com', '98244', '9824471961', 1);

-- --------------------------------------------------------

--
-- Table structure for table `following`
--

CREATE TABLE `following` (
  `from_userid` int(11) NOT NULL,
  `to_userid` int(11) NOT NULL,
  `status` varchar(15) NOT NULL,
  `date` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `following`
--

INSERT INTO `following` (`from_userid`, `to_userid`, `status`, `date`) VALUES
(2, 4, 'pending', '2024-08-31 04:33:41');

-- --------------------------------------------------------

--
-- Table structure for table `job_applied_to`
--

CREATE TABLE `job_applied_to` (
  `application_id` int(10) NOT NULL,
  `user_id` int(10) DEFAULT NULL,
  `user_username` varchar(50) DEFAULT NULL,
  `company_id` int(10) DEFAULT NULL,
  `company_name` varchar(50) DEFAULT NULL,
  `application_resume` longtext NOT NULL,
  `application_date` date DEFAULT current_timestamp(),
  `application_status` varchar(50) DEFAULT 'Pending'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `job_applied_to`
--

INSERT INTO `job_applied_to` (`application_id`, `user_id`, `user_username`, `company_id`, `company_name`, `application_resume`, `application_date`, `application_status`) VALUES
(1, 1, 'john_doe', 101, 'TechCorp', '', '2024-08-20', 'Accepted'),
(3, 2, 'user1', 2, 'Google', 'gbuxiqiuxnoxpqo', NULL, 'Pending'),
(4, 2, 'user1', 4, 'Microsoft', 'gbuxiqiuxnoxpqo', NULL, 'Pending'),
(5, 2, 'user1', 3, 'Apple', 'gbuxiqiuxnoxpqo', NULL, 'Pending'),
(6, 2, 'user1', 7, 'Naz', 'gbuxiqiuxnoxpqo', '2024-08-30', 'Pending'),
(7, 2, 'user1', 1, 'TCS1', 'gbuxiqiuxnoxpqo', '2024-08-31', 'Pending');

-- --------------------------------------------------------

--
-- Table structure for table `login_history`
--

CREATE TABLE `login_history` (
  `user_id` int(10) DEFAULT NULL,
  `user_username` varchar(50) DEFAULT NULL,
  `user_last_login` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `login_history`
--

INSERT INTO `login_history` (`user_id`, `user_username`, `user_last_login`) VALUES
(2, 'user1', '2024-08-29 19:44:55'),
(2, 'user1', '2024-08-29 19:48:12'),
(2, 'user1', '2024-08-30 04:49:03'),
(2, 'user1', '2024-08-30 04:51:11'),
(2, 'user1', '2024-08-30 04:52:35'),
(2, 'user1', '2024-08-30 04:53:12'),
(2, 'user1', '2024-08-30 06:18:33'),
(2, 'user1', '2024-08-30 06:20:32'),
(2, 'user1', '2024-08-30 16:01:42'),
(2, 'user1', '2024-08-30 16:14:27'),
(2, 'user1', '2024-08-31 03:42:51'),
(2, 'user1', '2024-08-31 04:10:50'),
(2, 'user1', '2024-08-31 04:19:43'),
(2, 'user1', '2024-08-31 04:22:40'),
(2, 'user1', '2024-08-31 04:24:15'),
(2, 'user1', '2024-08-31 04:25:03'),
(2, 'user1', '2024-08-31 04:26:57'),
(2, 'user1', '2024-08-31 04:32:19'),
(2, 'user1', '2024-08-31 04:37:00');

-- --------------------------------------------------------

--
-- Table structure for table `rejected_user`
--

CREATE TABLE `rejected_user` (
  `rejected_id` int(10) NOT NULL,
  `user_id` int(10) DEFAULT NULL,
  `user_username` varchar(50) DEFAULT NULL,
  `company_id` int(10) DEFAULT NULL,
  `company_name` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `rejected_user`
--

INSERT INTO `rejected_user` (`rejected_id`, `user_id`, `user_username`, `company_id`, `company_name`) VALUES
(1, 1, 'john_doe', 101, 'TechCorp'),
(2, 1, 'john_doe', 101, 'TechCorp'),
(3, 1, 'john_doe', 101, 'TechCorp');

-- --------------------------------------------------------

--
-- Table structure for table `user`
--

CREATE TABLE `user` (
  `user_id` int(11) NOT NULL,
  `user_username` varchar(50) NOT NULL,
  `user_fullname` varchar(50) DEFAULT NULL,
  `user_email` varchar(100) NOT NULL,
  `user_password` varchar(50) NOT NULL,
  `user_phone_number` varchar(15) DEFAULT NULL,
  `user_resume` longtext NOT NULL,
  `user_created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `user`
--

INSERT INTO `user` (`user_id`, `user_username`, `user_fullname`, `user_email`, `user_password`, `user_phone_number`, `user_resume`, `user_created_at`) VALUES
(1, 'john_doe', 'John Doe', 'john.doe@example.com', 'password123', '123-456-7890', 'john_doe_resume.pdf', '2024-08-20 19:34:45'),
(2, 'user1', 'naznin', 'naz@abc.com', 'pass123', '43765786', 'gbuxiqiuxnoxpqo', '2024-08-21 03:30:18'),
(3, 'v', 'v', 'v', 'v', 'v', 'v', '2024-08-21 04:05:44'),
(4, 'aaa', 'Aaa', 'aa@gmail.com', 'abc!aaa!', '1234567890', 'Resume\n============================\n\nName: aaa\nAddress: aaa\nPhone: 2143325\nEmail: cwkql@gmail.com\n\nEducation:\naaa\n\nExperience:\nawsq\n\nSkills:\nwdxs\n\nAchievements:\ndqadqsw\n\nHobbies:\nqwdqswqd\n\n============================\nEnd of Resume\n', '2024-08-30 09:05:47'),
(5, 'abc1', 'asdfg', 'abc@gmail.com', 'abcd@123', '1234567890', 'Resume\n============================\n\nName: dgfg\nAddress: gfdjgjh\nPhone: 2345567890\nEmail: abcd@gmail.com\n\nEducation:\nbtech\n\nExperience:\ncoding\n\nSkills:\njava\n\nAchievements:\ntwss\n\nHobbies:\nfhgjhk\n\n============================\nEnd of Resume\n', '2024-08-31 03:48:41');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `accepted_user`
--
ALTER TABLE `accepted_user`
  ADD PRIMARY KEY (`accepted_id`);

--
-- Indexes for table `admin`
--
ALTER TABLE `admin`
  ADD PRIMARY KEY (`admin_id`),
  ADD UNIQUE KEY `admin_username` (`admin_username`),
  ADD UNIQUE KEY `email` (`email`);

--
-- Indexes for table `bio`
--
ALTER TABLE `bio`
  ADD KEY `join` (`user_id`);

--
-- Indexes for table `company`
--
ALTER TABLE `company`
  ADD PRIMARY KEY (`company_id`),
  ADD UNIQUE KEY `company_name` (`company_name`),
  ADD UNIQUE KEY `company_email` (`company_email`);

--
-- Indexes for table `job_applied_to`
--
ALTER TABLE `job_applied_to`
  ADD PRIMARY KEY (`application_id`);

--
-- Indexes for table `rejected_user`
--
ALTER TABLE `rejected_user`
  ADD PRIMARY KEY (`rejected_id`);

--
-- Indexes for table `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`user_id`),
  ADD UNIQUE KEY `user_username` (`user_username`),
  ADD UNIQUE KEY `user_email` (`user_email`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `accepted_user`
--
ALTER TABLE `accepted_user`
  MODIFY `accepted_id` int(10) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `admin`
--
ALTER TABLE `admin`
  MODIFY `admin_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `company`
--
ALTER TABLE `company`
  MODIFY `company_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `job_applied_to`
--
ALTER TABLE `job_applied_to`
  MODIFY `application_id` int(10) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `rejected_user`
--
ALTER TABLE `rejected_user`
  MODIFY `rejected_id` int(10) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `user`
--
ALTER TABLE `user`
  MODIFY `user_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `bio`
--
ALTER TABLE `bio`
  ADD CONSTRAINT `join` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
