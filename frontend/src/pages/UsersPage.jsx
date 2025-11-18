import React, { useEffect, useState } from 'react';
import apiClient from '../api/client';

function UsersPage() {
  const [users, setUsers] = useState([]);

  useEffect(() => {
    apiClient.get('/users').then((response) => setUsers(response.data)).catch(() => {
      setUsers([]);
    });
  }, []);

  return (
    <div className="card">
      <h2>사용자 목록</h2>
      {users.length === 0 ? (
        <p>데이터를 불러오려면 백엔드 API를 연결하세요.</p>
      ) : (
        <ul>
          {users.map((user) => (
            <li key={user.id}>
              {user.name} ({user.username}) - {user.role}
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}

export default UsersPage;
