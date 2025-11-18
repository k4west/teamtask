import React from 'react';
import { NavLink } from 'react-router-dom';

function Header() {
  return (
    <header>
      <nav>
        <NavLink className="nav-link" to="/" end>
          대시보드
        </NavLink>
        <NavLink className="nav-link" to="/users">
          사용자
        </NavLink>
        <NavLink className="nav-link" to="/classes">
          클래스
        </NavLink>
        <NavLink className="nav-link" to="/tasks">
          과제/업무
        </NavLink>
      </nav>
    </header>
  );
}

export default Header;
