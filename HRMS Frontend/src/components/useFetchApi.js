import { useCallback, useEffect, useRef, useState } from 'react'

// Use this hook when a component needs to load data from an API.
// Example: const { data, loading, error } = useFetchApi('/api/users')
export function useFetchApi(url, options = {}, loadImmediately = true) {
  const [data, setData] = useState(null)
  const [loading, setLoading] = useState(loadImmediately && Boolean(url))
  const [error, setError] = useState(null)
  const requestController = useRef(null)

  const fetchData = useCallback(
    async (extraOptions = {}) => {
      if (!url) {
        return null
      }

      // Cancel the previous request if a new one starts.
      requestController.current?.abort()
      const controller = new AbortController()
      requestController.current = controller

      setLoading(true)
      setError(null)

      try {
        const response = await fetch(url, {
          ...options,
          ...extraOptions,
          headers: {
            'Content-Type': 'application/json',
            ...options.headers,
            ...extraOptions.headers,
          },
          signal: controller.signal,
        })

        if (!response.ok) {
          throw new Error(`Request failed with status ${response.status}`)
        }

        const responseData = await response.json()
        setData(responseData)
        return responseData
      } catch (requestError) {
        // Aborted requests are expected when a component is removed.
        if (requestError.name !== 'AbortError') {
          setError(requestError)
        }
        return null
      } finally {
        if (!controller.signal.aborted) {
          setLoading(false)
        }
      }
    },
    [options, url],
  )

  useEffect(() => {
    if (loadImmediately && url) {
      fetchData()
    }

    return () => requestController.current?.abort()
  }, [fetchData, loadImmediately, url])

  return {
    data,
    loading,
    error,
    fetchData,
  }
}
