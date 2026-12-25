//package com.techcycle.security;
//
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import com.techcycle.entities.User;
//import com.techcycle.repository.UserRepository;
//
//import lombok.RequiredArgsConstructor;
//
//@Service
//@Transactional(readOnly = true)
//@RequiredArgsConstructor
//public class CustomUserDetailsServiceImpl implements UserDetailsService {
//	private final UserRepository userRepository;
//
//	@Override
//	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
//		User user=userRepository.findByEmail(email)
//				.orElseThrow(() -> new UsernameNotFoundException("User by this email doesn't exist !!!!!"));
//		//=> user by email - exists
//		return new CustomUserDetailsImpl(user.getUserId(),user.getEmail(),user.getPassword(),user.getUserRole(),user.getName());
//	}
//
//}
