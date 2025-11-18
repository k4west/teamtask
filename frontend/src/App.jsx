import React from 'react';
import { useRoutes } from 'react-router-dom';
import MainLayout from './layouts/MainLayout';
import routes from './routes';

function App() {
  const element = useRoutes([
    {
      element: <MainLayout />,
      children: routes,
    },
  ]);

  return element;
}

export default App;
