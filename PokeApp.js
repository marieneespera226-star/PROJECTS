import React, { useState, useEffect } from 'react';
import { View, Text, ScrollView, StyleSheet } from 'react-native';

export default function App() {
  const [pokemon, setPokemon] = useState([]); // fetched data
  const [loading, setLoading] = useState(true); // loading status
  const [error, setError] = useState(''); // error message

  // Runs once when the component mounts
  useEffect(() => {
    const getPokemon = async () => {
      try {
        const response = await fetch('https://pokeapi.co/api/v2/pokemon?limit=20');

        if (!response.ok) {
          throw new Error('Request failed: ' + response.status);
        }

        const data = await response.json();
        setPokemon(data.results);
      } catch (err) {
        setError(err.message);
      } finally {
        setLoading(false);
      }
    };

    getPokemon();
  }, []);

  return (
    <View style={styles.container}>
      <Text style={styles.title}>Pokemon List</Text>

      {loading && <Text>Loading...</Text>}

      {error !== '' && <Text style={styles.error}>{error}</Text>}

      <ScrollView>
        {pokemon.map((item, index) => (
          <Text key={item.name} style={styles.item}>
            {index + 1}. {item.name}
          </Text>
        ))}
      </ScrollView>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    paddingTop: 60,
    paddingHorizontal: 20,
    backgroundColor: '#fff',
  },
  title: {
    fontSize: 22,
    fontWeight: 'bold',
    marginBottom: 12,
  },
  item: {
    fontSize: 18,
    paddingVertical: 8,
  },
  error: {
    color: 'red',
  },
});