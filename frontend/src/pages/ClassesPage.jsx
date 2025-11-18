import React, { useEffect, useState } from 'react';
import apiClient from '../api/client';

function ClassesPage() {
  const [classes, setClasses] = useState([]);

  useEffect(() => {
    apiClient.get('/classes').then((response) => setClasses(response.data)).catch(() => {
      setClasses([]);
    });
  }, []);

  return (
    <div className="card">
      <h2>클래스 목록</h2>
      {classes.length === 0 ? (
        <p>백엔드 API를 연결해 클래스를 불러오세요.</p>
      ) : (
        <ul>
          {classes.map((item) => (
            <li key={item.id}>
              {item.name} {item.description && `- ${item.description}`}
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}

export default ClassesPage;
