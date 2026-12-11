package bank

import "testing"

func makeStore(balances map[string]int64) *Store {
	s := NewStore()
	for id, b := range balances {
		s.Add(&Account{ID: id, Owner: id, Balance: b})
	}
	return s
}

func balance(t *testing.T, s *Store, id string) int64 {
	t.Helper()
	a, err := s.Get(id)
	if err != nil {
		t.Fatalf("get %s: %v", id, err)
	}
	return a.Balance
}

func wantEqual(t *testing.T, name string, want, got int64) {
	t.Helper()
	if want != got {
		t.Errorf("%s: want %d, got %d", name, want, got)
	}
}
