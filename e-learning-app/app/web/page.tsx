"use client";

import { useEffect, useState } from "react";
import {
  getVideoBySlug,
  getVideos,
  type Video,
} from "@/features/video/api";

export default function Page() {
  const [videos, setVideos] = useState<Video[]>([]);
  const [selectedVideo, setSelectedVideo] = useState<Video | null>(null);
  const [loading, setLoading] = useState(true);
  const [detailLoading, setDetailLoading] = useState<string | null>(null);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    const controller = new AbortController();

    getVideos(controller.signal)
      .then((page) => setVideos(page.content))
      .catch((requestError: unknown) => {
        if (!controller.signal.aborted) {
          setError(
            requestError instanceof Error
              ? requestError.message
              : "Unable to load videos.",
          );
        }
      })
      .finally(() => {
        if (!controller.signal.aborted) {
          setLoading(false);
        }
      });

    return () => controller.abort();
  }, []);

  async function showVideoDetails(slug: string) {
    setDetailLoading(slug);
    setError(null);

    try {
      setSelectedVideo(await getVideoBySlug(slug));
    } catch (requestError) {
      setError(
        requestError instanceof Error
          ? requestError.message
          : "Unable to load video details.",
      );
    } finally {
      setDetailLoading(null);
    }
  }

  return (
    <main className="mx-auto flex w-full max-w-5xl flex-1 flex-col gap-8 px-6 py-12">
      <header>
        <p className="text-sm font-semibold uppercase tracking-widest text-blue-600">
          E-learning
        </p>
        <h1 className="mt-2 text-4xl font-bold tracking-tight">Video lessons</h1>
        <p className="mt-3 text-zinc-600 dark:text-zinc-400">
          Video data is loaded through the authenticated BFF gateway.
        </p>
      </header>

      {loading && <p role="status">Loading videos…</p>}

      {error && (
        <p
          role="alert"
          className="rounded-lg border border-red-300 bg-red-50 p-4 text-red-800 dark:bg-red-950 dark:text-red-200"
        >
          {error} Access this page through the BFF gateway and make sure you are
          signed in.
        </p>
      )}

      {!loading && !error && videos.length === 0 && (
        <p>No video lessons are available yet.</p>
      )}

      <section className="grid gap-4 sm:grid-cols-2" aria-label="Video lessons">
        {videos.map((video) => (
          <article
            key={video.id}
            className="rounded-xl border border-zinc-200 bg-white p-5 shadow-sm dark:border-zinc-800 dark:bg-zinc-950"
          >
            <h2 className="text-xl font-semibold">{video.title}</h2>
            <p className="mt-2 text-sm text-zinc-600 dark:text-zinc-400">
              Duration: {video.duration}
            </p>
            <button
              type="button"
              onClick={() => showVideoDetails(video.slug)}
              disabled={detailLoading === video.slug}
              className="mt-5 rounded-lg bg-blue-600 px-4 py-2 text-sm font-semibold text-white transition hover:bg-blue-700 disabled:cursor-wait disabled:opacity-60"
            >
              {detailLoading === video.slug ? "Loading…" : "View details"}
            </button>
          </article>
        ))}
      </section>

      {selectedVideo && (
        <section className="rounded-xl bg-zinc-100 p-6 dark:bg-zinc-900">
          <h2 className="text-2xl font-semibold">{selectedVideo.title}</h2>
          <dl className="mt-4 grid gap-3 text-sm sm:grid-cols-2">
            <div>
              <dt className="text-zinc-500">YouTube ID</dt>
              <dd className="font-medium">{selectedVideo.youtubeId}</dd>
            </div>
            <div>
              <dt className="text-zinc-500">Course</dt>
              <dd className="font-medium">
                {selectedVideo.courseSlug ?? "Not assigned"}
              </dd>
            </div>
          </dl>
        </section>
      )}
    </main>
  );
}
