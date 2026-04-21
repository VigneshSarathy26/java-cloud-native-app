node default {
  package { 'docker':
    ensure => installed,
  }

  service { 'docker':
    ensure => running,
    enable => true,
  }

  # Ensure the application user exists
  user { 'ecommerce':
    ensure => present,
    shell  => '/bin/bash',
  }
}
